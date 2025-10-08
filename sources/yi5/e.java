package yi5;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class e {
    public static final Class a(ClassLoader classLoader, String fqName) {
        o.g(classLoader, "<this>");
        o.g(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
