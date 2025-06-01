# clean cpp code
make -C cpp-mus clean
cd cpp-mus/crs
antlr4-clean -cpp
cd ../..

cd mus2Grammar
antlr4-clean
cd ..
rm cagent/*
rm ./*.o
