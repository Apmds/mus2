.PHONY: all clean

# Diretórios relativos
CRS_DIR=../crs
CRS_BODY_DIR=$(CRS_DIR)/body

# Fonte da biblioteca
LIB_SOURCES=SceneLoader.cpp $(wildcard $(CRS_DIR)/*.cpp) $(wildcard $(CRS_BODY_DIR)/*.cpp)
LIB_OBJECTS=$(LIB_SOURCES:.cpp=.o)

# Fonte local (diretório atual, exceto main.cpp)
LOCAL_SOURCES=$(filter-out $(notdir $(MAIN)), $(wildcard ./*.cpp))
LOCAL_OBJECTS=$(LOCAL_SOURCES:.cpp=.o)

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
MAIN_LDFLAGS=$(LDFLAGS) -lRobSock
MAIN_CXXFLAGS=$(CXXFLAGS) -I.

# Target padrão
all: $(TARGET)

# Compilar biblioteca libloader.a
$(LIB_TARGET): $(LIB_OBJECTS)
	$(AR) rcs $@ $^

# Objeto principal
MAIN_OBJ=$(notdir $(MAIN:.cpp=.o))

# Compilar main + fontes locais + biblioteca
$(TARGET): $(MAIN_OBJ) $(LOCAL_OBJECTS) $(LIB_TARGET)
	$(CXX) $(MAIN_CXXFLAGS) $^ -o $@ $(MAIN_LDFLAGS)

# Regra padrão para .cpp -> .o
%.o: %.cpp
	$(CXX) $(CXXFLAGS) -c $< -o $@

# Regra específica para main.cpp (com caminho completo)
$(MAIN_OBJ): $(MAIN)
	$(CXX) $(CXXFLAGS) -c $< -o $@

# Limpeza
clean:
	rm -f $(LIB_OBJECTS) $(LOCAL_OBJECTS) $(MAIN_OBJ) $(LIB_TARGET) $(TARGET)
