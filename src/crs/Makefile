.PHONY: all clean cleanall body

GRAMMAR=crsLexer.g4 crsParser.g4
TARGETS_CPP=crsLexer.cpp crsParser.cpp crsParserBaseVisitor.cpp crsParserVisitor.cpp interpreter.cpp $(wildcard body/*.cpp)
OBJS=$(TARGETS_CPP:cpp=o) crsMain.o
TARGET=crsMain

CFLAGS=-Wall -ggdb -pthread -std=gnu++17 -I/usr/local/include/antlr4-runtime
LDFLAGS=-lantlr4-runtime

all: $(TARGET)

$(TARGETS_CPP): $(GRAMMAR)
	antlr4 -cpp crsLexer.g4
	antlr4 -cpp -visitor crsParser.g4

%.o: %.cpp
	g++ $(CFLAGS) -c $< -o $@

$(TARGET): $(GRAMMAR) $(TARGETS_CPP) $(OBJS)
	g++ $(CFLAGS) $(OBJS) $(LDFLAGS) -o $(TARGET)

body: $(patsubst %.cpp,%.o,$(wildcard body/*.cpp))

clean:
	rm -fv $(OBJS) core

cleanall: clean
	antlr4-clean -cpp
	rm -fv $(TARGET)