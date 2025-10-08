package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class s2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ s2[] f434500d;

    static {
        s2[] s2VarArr = {new s2("FILE", 0, 1), new s2("ARTICLE", 1, 2)};
        f434500d = s2VarArr;
        wh5.b.a(s2VarArr);
    }

    public s2(String str, int i16, int i17) {
    }

    public static s2 valueOf(String str) {
        return (s2) Enum.valueOf(s2.class, str);
    }

    public static s2[] values() {
        return (s2[]) f434500d.clone();
    }
}
