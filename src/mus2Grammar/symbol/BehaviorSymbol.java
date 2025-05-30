package symbol;
import java.util.ArrayList;
import java.util.List;

import type.StringType;

public class BehaviorSymbol extends Symbol<String> {
    private List<InputSymbol<?>> inputs;

    public BehaviorSymbol(String name) { // Como BehaviorSymbol não tem tipo de retorno por enquanto, assume-se que tem tipo String (devia ser tipo void)
        super(name, new StringType());

        inputs = new ArrayList<>();
    }
    
    public void addInput(InputSymbol<?> input) {
        inputs.add(input);
    }

    public List<InputSymbol<?>> inputs() {
        return inputs;
    }
}