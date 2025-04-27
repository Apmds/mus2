# Instalação e Uso do Runtime ANTLR4 para C++ no Arch Linux

## Compilar e rodar
```bash
make body
make all
./crsMain <nomeDoFicheiro>
```

## Instalação do Runtime ANTLR4 para C++

1. Clonar o repositório ANTLR4:

   ```bash
   git clone https://github.com/antlr/antlr4.git
   ```

2. Navegar para o diretório do runtime C++:

   ```bash
   cd antlr4/runtime/Cpp
   ```

3. Criar um diretório de compilação:

   ```bash
   mkdir build
   cd build
   ```

4. Configurar o build com CMake:

   ```bash
   cmake ..
   ```

5. Compilar o runtime:

   ```bash
   make
   ```

6. Instalar o runtime:

   ```bash
   sudo make install
   ```

## Uso do Runtime ANTLR4

Configurar a variável de ambiente para localizar a biblioteca em tempo de execução:

```bash
export LD_LIBRARY_PATH=/usr/local/lib:$LD_LIBRARY_PATH
```