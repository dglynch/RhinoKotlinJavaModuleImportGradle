import org.mozilla.javascript.ScriptableObject;

public class ExampleParent extends ScriptableObject {
    @Override
    public String getClassName() {
        return "ExampleParent";
    }
}
