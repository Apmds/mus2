cmake_minimum_required(VERSION 3.10)

project(crsGrammar)

# Definir o diretório de cabeçalhos do ANTLR4
include_directories(SYSTEM /usr/local/include/antlr4-runtime)

# Definir o diretório das bibliotecas do ANTLR4
link_directories(/usr/local/lib)

# Adicionar os arquivos fonte
set(SOURCES
        crsMain.cpp
        crsLexer.cpp
        crsParser.cpp
        body/point.cpp
        body/beacon.cpp
        body/spot.cpp
        body/target.cpp
        body/scene.cpp
        body/wall.cpp
        body/pose.cpp
        body/angle.cpp
)

# Adicionar os arquivos de cabeçalho gerados pelo ANTLR4
set(HEADERS
        crsLexer.h
        crsParser.h
        head/point.h
        head/beacon.h
        head/target.h
        head/spot.h
        head/scene.h
        head/all.h
        head/wall.h
        head/types.h
        head/angle.h
        head/pose.h
)

# Criar o executável
add_executable(crsGrammar ${SOURCES} ${HEADERS})

# Linkar a biblioteca ANTLR4 ao projeto
target_link_libraries(crsGrammar antlr4-runtime)
