package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class w3 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ w3[] f434667d;

    static {
        w3[] w3VarArr = {new w3("DESC_STICKY", 0, 1), new w3("UNFOLD_BTN_SHOW", 1, 2), new w3("UNFOLD_BTN_CLICK", 2, 3)};
        f434667d = w3VarArr;
        wh5.b.a(w3VarArr);
    }

    public w3(String str, int i16, int i17) {
    }

    public static w3 valueOf(String str) {
        return (w3) Enum.valueOf(w3.class, str);
    }

    public static w3[] values() {
        return (w3[]) f434667d.clone();
    }
}
