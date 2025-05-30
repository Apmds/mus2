package type;

// AVISO: APENAS USAR PARA LISTTYPE EM QUE O TIPO INTERNO NÃO INTERESSA
public class AnyType extends Type {
    protected AnyType() {
        super("any");
    }
    
    @Override
    public boolean subtype(Type other) {    // Este pode ser usado em qualquer situação
        return true;
    }
}