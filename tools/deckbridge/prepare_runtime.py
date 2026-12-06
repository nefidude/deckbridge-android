#!/usr/bin/env python3
"""Stage byte-identical runtime inputs from the pinned DroidDeck release."""

import argparse
import hashlib
from pathlib import Path, PurePosixPath
import shutil
import tempfile
import urllib.request
from zipfile import ZipFile


APK_URL = "https://github.com/Droid-Deck/DroidDeck/releases/download/0.7.11/DroidDeck-0.7.11.apk"
APK_SHA256 = "bbcdc476bc51e2e3701b161db4a3eca50aa58a1c57697117d13aa74f73e3573b"


def check_digest(apk: Path) -> None:
    with apk.open("rb") as stream:
        digest = hashlib.file_digest(stream, "sha256").hexdigest()
    if digest != APK_SHA256:
        raise ValueError("DroidDeck APK does not match the pinned SHA-256")


def prepare(apk: Path, output: Path) -> None:
    check_digest(apk)
    if output.exists():
        raise FileExistsError(f"Choose a new staging directory: {output}")
    output.parent.mkdir(parents=True, exist_ok=True)
    with tempfile.TemporaryDirectory(dir=output.parent) as work:
        staged = Path(work) / "runtime"
        staged.mkdir()
        with ZipFile(apk) as archive:
            for member in archive.infolist():
                if member.is_dir() or not member.filename.startswith(("assets/", "lib/arm64-v8a/")):
                    continue
                if member.filename.startswith("assets/dexopt/"):
                    continue
                relative = PurePosixPath(member.filename)
                if relative.is_absolute() or ".." in relative.parts or any(
                    ":" in part or "\\" in part for part in relative.parts
                ):
                    raise ValueError(f"Unsafe APK entry: {member.filename}")
                target = staged.joinpath(*relative.parts)
                target.parent.mkdir(parents=True, exist_ok=True)
                with archive.open(member) as source, target.open("xb") as dest:
                    shutil.copyfileobj(source, dest)
        shutil.copyfile(Path(__file__).with_name("packs.properties"), staged / "packs.properties")
        (staged / "upstream.sha256").write_text(APK_SHA256 + "\n", encoding="ascii")
        staged.rename(output)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("output", type=Path, help="New directory for the verified runtime files")
    parser.add_argument("--apk", type=Path, help="Local copy of the upstream APK")
    args = parser.parse_args()
    if args.apk is not None:
        prepare(args.apk, args.output)
        return

    with tempfile.TemporaryDirectory() as work:
        apk = Path(work) / "DroidDeck.apk"
        with urllib.request.urlopen(APK_URL, timeout=60) as source, apk.open("wb") as dest:
            shutil.copyfileobj(source, dest)
        prepare(apk, args.output)


if __name__ == "__main__":
    main()
