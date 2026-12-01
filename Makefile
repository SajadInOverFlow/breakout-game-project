# Usage: make | make run | make clean
JAVA_RELEASE := 11
MAIN := ap.project.Main
OUT  := out
CP   := lib/acm.jar
SRC  := $(shell find src -name '*.java')

.PHONY: build run clean

build:
	@mkdir -p $(OUT)
	javac --release $(JAVA_RELEASE) -encoding UTF-8 -Xlint:all,-removal,-serial,-deprecation -cp $(CP) -d $(OUT) $(SRC)

run: build
	java -cp $(OUT):$(CP) $(MAIN)

clean:
	rm -rf $(OUT)
