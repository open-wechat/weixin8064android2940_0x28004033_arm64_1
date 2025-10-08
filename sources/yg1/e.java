package yg1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f436589d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f436590e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f436591f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f436592g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f436593h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f436594i;

    /* renamed from: m, reason: collision with root package name */
    public static final e f436595m;

    /* renamed from: n, reason: collision with root package name */
    public static final e f436596n;

    /* renamed from: o, reason: collision with root package name */
    public static final e f436597o;

    /* renamed from: p, reason: collision with root package name */
    public static final e f436598p;

    /* renamed from: q, reason: collision with root package name */
    public static final e f436599q;

    /* renamed from: r, reason: collision with root package name */
    public static final e f436600r;

    /* renamed from: s, reason: collision with root package name */
    public static final e f436601s;

    /* renamed from: t, reason: collision with root package name */
    public static final e f436602t;

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ e[] f436603u;

    static {
        e eVar = new e("SKIP_BACKUP_MSG_FOR_ABSENT", 0, 100);
        f436589d = eVar;
        e eVar2 = new e("SKIP_BACKUP_MSG_FOR_MALFORMED", 1, 101);
        f436590e = eVar2;
        e eVar3 = new e("SKIP_BACKUP_MSG_FOR_ZERO_SVR_ID", 2, 103);
        f436591f = eVar3;
        e eVar4 = new e("SKIP_BACKUP_MSG_FOR_EXCEPTION", 3, 104);
        f436592g = eVar4;
        e eVar5 = new e("SKIP_BACKUP_MSG_FOR_PACKET_FAILED", 4, 105);
        f436593h = eVar5;
        e eVar6 = new e("SKIP_BACKUP_MEDIA_FOR_MALFORMED", 5, 111);
        f436594i = eVar6;
        e eVar7 = new e("RESTORE_PREPARE_IMPORTING", 6, 120);
        f436595m = eVar7;
        e eVar8 = new e("RESTORE_COMPLEMENT", 7, 121);
        f436596n = eVar8;
        e eVar9 = new e("RESTORE_INSERTED", 8, 122);
        f436597o = eVar9;
        e eVar10 = new e("SKIP_RESTORE_MSG_FOR_EXIST", 9, 123);
        f436598p = eVar10;
        e eVar11 = new e("SKIP_RESTORE_MSG_FOR_MALFORMED", 10, 124);
        f436599q = eVar11;
        e eVar12 = new e("SKIP_RESTORE_MSG_FOR_ZERO_SVR_ID", 11, 125);
        f436600r = eVar12;
        e eVar13 = new e("SKIP_RESTORE_MSG_FOR_LOGICAL", 12, 126);
        f436601s = eVar13;
        e eVar14 = new e("SKIP_RESTORE_MEDIA_FOR_EXCEPTION", 13, 127);
        f436602t = eVar14;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, eVar10, eVar11, eVar12, eVar13, eVar14, new e("DETAIL_VIDEO_MEDIA", 14, 200)};
        f436603u = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16, int i17) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f436603u.clone();
    }
}
