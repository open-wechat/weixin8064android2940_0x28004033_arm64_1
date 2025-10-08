package yt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class j3 {

    /* renamed from: d, reason: collision with root package name */
    public static final j3 f439270d;

    /* renamed from: e, reason: collision with root package name */
    public static final j3 f439271e;

    /* renamed from: f, reason: collision with root package name */
    public static final j3 f439272f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j3[] f439273g;

    static {
        j3 j3Var = new j3("UNREAD_COUNT_TYPE_NO", 0, 0);
        f439270d = j3Var;
        j3 j3Var2 = new j3("UNREAD_COUNT_TYPE_MUTED", 1, 1);
        f439271e = j3Var2;
        j3 j3Var3 = new j3("UNREAD_COUNT_TYPE_SHOW", 2, 2);
        f439272f = j3Var3;
        j3[] j3VarArr = {j3Var, j3Var2, j3Var3};
        f439273g = j3VarArr;
        wh5.b.a(j3VarArr);
    }

    public j3(String str, int i16, int i17) {
    }

    public static j3 valueOf(String str) {
        return (j3) Enum.valueOf(j3.class, str);
    }

    public static j3[] values() {
        return (j3[]) f439273g.clone();
    }
}
