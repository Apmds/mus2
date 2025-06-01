package symbol;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import type.BehaviorType;

public class BehaviorSymbol<T extends Type> extends Symbol<String> {
    private List<InputSymbol<?>> inputs;
    private OutputSymbol<?> output = null;
    private T returnType;

    public BehaviorSymbol(String name) { // Como BehaviorSymbol não tem tipo de retorno por enquanto, assume-se que tem tipo String (devia ser tipo void)
        super(name, new BehaviorType());

        inputs = new ArrayList<>();
    }
    
    public void addInput(InputSymbol<?> input) {
        inputs.add(input);
    }
    public void setOutput(OutputSymbol<?> output){ this.output = output;}

    public OutputSymbol<?> output(){ return this.output;};

    public List<InputSymbol<?>> inputs() {
        return inputs;
    }

    public int numberOfInputs() {
        return inputs.size();
    }

    public int numberOfNecessaryInputs() {
        return numberOfInputs() - numberOfPredefinedInputs();
    }

    public int numberOfPredefinedInputs() {
        int res = 0;
        for (InputSymbol<?> inputSymbol : inputs) {
            if (inputSymbol.predefined()) {
                res++;
            }
        }
        return res;
    }

    public T returnType() {
        return returnType;
    }
}