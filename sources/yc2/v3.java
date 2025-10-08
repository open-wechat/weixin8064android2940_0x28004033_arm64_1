package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class v3 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ v3[] f434640d;

    static {
        v3[] v3VarArr = {new v3("TYPE", 0, "type"), new v3("DOC", 1, "doc")};
        f434640d = v3VarArr;
        wh5.b.a(v3VarArr);
    }

    public v3(String str, int i16, String str2) {
    }

    public static v3 valueOf(String str) {
        return (v3) Enum.valueOf(v3.class, str);
    }

    public static v3[] values() {
        return (v3[]) f434640d.clone();
    }
}
