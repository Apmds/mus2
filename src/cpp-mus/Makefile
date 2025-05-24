.PHONY: all clean

# Diretórios relativos
CRS_DIR=../crs
CRS_BODY_DIR=$(CRS_DIR)/body

# Fonte da biblioteca
LIB_SOURCES=SceneLoader.cpp $(wildcard $(CRS_DIR)/*.cpp) $(wildcard $(CRS_BODY_DIR)/*.cpp)
LIB_OBJECTS=$(LIB_SOURCES:.cpp=.o)

# Parâmetros externos
MAIN ?= main.cpp
TARGET ?= main
LIB_TARGET=libloader.a

# Compilador e flags
CXX=g++
AR=ar
CXXFLAGS=-Wall -ggdb -pthread -std=gnu++17 \
  -I/usr/local/include/antlr4-runtime \
  -I$(CRS_DIR) -I$(CRS_BODY_DIR)
LDFLAGS=-L. -lloader -lantlr4-runtime
MAIN_LDFLAGS=-L. -lloader -lantlr4-runtime -lRobSock
MAIN_CXXFLAGS=$(CXXFLAGS) -I.

# Target padrão
all: $(TARGET)

# Regra para compilar a biblioteca
$(LIB_TARGET): $(LIB_OBJECTS)
	$(AR) rcs $@ $^

# Objeto do main (tirando path)
MAIN_OBJ=$(notdir $(MAIN:.cpp=.o))

# Regra principal: compilar main e linkar com a lib
$(TARGET): $(MAIN_OBJ) $(LIB_TARGET)
	$(CXX) $(MAIN_CXXFLAGS) $(MAIN_OBJ) -o $@ $(MAIN_LDFLAGS)

# Compilar .cpp em .o
%.o: %.cpp
	$(CXX) $(CXXFLAGS) -c $< -o $@

# Regra específica para compilar main (com caminho completo)
$(MAIN_OBJ): $(MAIN)
	$(CXX) $(CXXFLAGS) -c $< -o $@

# Limpeza
clean:
	rm -f $(LIB_OBJECTS) $(LIB_TARGET) $(MAIN_OBJ) $(TARGET)
