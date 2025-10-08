package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class y2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y2[] f434704d;

    static {
        y2[] y2VarArr = {new y2("ANCHOR_ANCHOR", 0, 1), new y2("ANCHOR_VISITOR", 1, 2)};
        f434704d = y2VarArr;
        wh5.b.a(y2VarArr);
    }

    public y2(String str, int i16, int i17) {
    }

    public static y2 valueOf(String str) {
        return (y2) Enum.valueOf(y2.class, str);
    }

    public static y2[] values() {
        return (y2[]) f434704d.clone();
    }
}
