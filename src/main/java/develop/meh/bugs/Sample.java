package develop.meh.bugs;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class Sample {
    static void main(@Nullable String[] args) {
        acceptsNull(null);
        if (args.length == 0 || args[0] != null) {
            throw new IllegalArgumentException();
        }
    }

    public void emptyMethod() {
    }

    public static void acceptsNull(@NonNull Boolean notnull) {
    }
}
