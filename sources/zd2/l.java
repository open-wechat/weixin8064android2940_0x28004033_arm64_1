package zd2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f443890d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f443891e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l[] f443892f;

    static {
        l lVar = new l("IDLE", 0, 1);
        f443890d = lVar;
        l lVar2 = new l("PLAYING", 1, 2);
        f443891e = lVar2;
        l[] lVarArr = {lVar, lVar2, new l("COMPLETE", 2, 3)};
        f443892f = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, int i17) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f443892f.clone();
    }
}
