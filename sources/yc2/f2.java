package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f2[] f433862d;

    static {
        f2[] f2VarArr = {new f2("MEMBER_LIST", 0, 1), new f2("COMMENT_LIST", 1, 2), new f2("LINK_MIC", 2, 3)};
        f433862d = f2VarArr;
        wh5.b.a(f2VarArr);
    }

    public f2(String str, int i16, int i17) {
    }

    public static f2 valueOf(String str) {
        return (f2) Enum.valueOf(f2.class, str);
    }

    public static f2[] values() {
        return (f2[]) f433862d.clone();
    }
}
