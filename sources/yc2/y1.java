package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class y1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y1[] f434703d;

    static {
        y1[] y1VarArr = {new y1("UNFOLLOW", 0, 0), new y1("FOLLOWED", 1, 1)};
        f434703d = y1VarArr;
        wh5.b.a(y1VarArr);
    }

    public y1(String str, int i16, int i17) {
    }

    public static y1 valueOf(String str) {
        return (y1) Enum.valueOf(y1.class, str);
    }

    public static y1[] values() {
        return (y1[]) f434703d.clone();
    }
}
