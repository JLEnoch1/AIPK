# AIPK — developer entry points.
# The goal is one place for the "local test / clean / package" loop so runtime
# artifacts never leak into the repo (see scripts/clean.sh for the wipe list).

.PHONY: test clean dist help

# Run the test suite, then strip Python caches it leaves behind.
test:
	pytest tests/ -v
	bash scripts/clean.sh

# Remove runtime artifacts + caches (never touches source).
clean:
	bash scripts/clean.sh

# Build deploy shards (calls pack.sh; output filenames are defined there).
dist:
	bash pack.sh --all

help:
	@echo "make test   - run tests, then strip caches"
	@echo "make clean  - remove runtime artifacts + caches"
	@echo "make dist   - build deploy shards via pack.sh"
