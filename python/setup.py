"""Fallback for setuptools older than 61, which does not read [project] in pyproject.toml."""
from setuptools import setup

setup(
    name="vardadieniai",
    version="1.0.1",
    description="Lithuanian name days calendar",
    url="https://dovanasuvardu.lt/vardadieniai/",
    package_dir={"": "src"},
    packages=["vardadieniai"],
    package_data={"vardadieniai": ["data/*.json"]},
    python_requires=">=3.9",
    entry_points={"console_scripts": ["vardadieniai = vardadieniai.cli:main"]},
)
