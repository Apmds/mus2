.PHONY: all clean lib main

# Diretórios relativos
CRS_DIR = crs
CRS_BODY_DIR = $(CRS_DIR)/body

# Arquivo da biblioteca
LIB_NAME = libmuscore.a

# Parâmetros externos
MAIN ?= main.cpp
TARGET ?= main

# Objeto principal (preserva apenas o nome do arquivo)
MAIN_OBJ = $(notdir $(MAIN:.cpp=.o))

# Fontes para a biblioteca (todos os cpp)
LIB_SOURCES = $(wildcard *.cpp) $(wildcard $(CRS_DIR)/*.cpp) $(wildcard $(CRS_BODY_DIR)/*.cpp)
LIB_OBJECTS = $(LIB_SOURCES:.cpp=.o)

# Compilador e flags
CXX = g++
AR = ar
CXXFLAGS = -Wall -ggdb -pthread -std=gnu++17 \
  -I/usr/local/include/antlr4-runtime \
  -I. -I$(CRS_DIR) -I$(CRS_BODY_DIR)
LDFLAGS = -L. -l:$(LIB_NAME) -lantlr4-runtime -lRobSock

# Target padrão
all: lib

# Regra para compilar apenas a biblioteca
lib: $(LIB_NAME)

# Compilar a biblioteca com todos os códigos (exceto main)
$(LIB_NAME): $(LIB_OBJECTS)
	$(AR) rcs $@ $^

# Regra padrão para .cpp -> .o
%.o: %.cpp
	$(CXX) $(CXXFLAGS) -c $< -o $@

# Limpeza
clean:
	rm -f $(LIB_OBJECTS) $(MAIN_OBJ) $(LIB_NAME) $(TARGET)
