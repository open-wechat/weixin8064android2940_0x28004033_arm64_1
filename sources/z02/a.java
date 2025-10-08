package z02;

import com.tencent.mm.plugin.report.service.g0;
import nt0.w1;
import wq4.xl0;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: a */
    public int f440931a = 1;

    /* renamed from: b */
    public int f440932b;

    /* renamed from: c */
    public int f440933c;

    /* renamed from: d */
    public int f440934d;

    /* renamed from: e */
    public String f440935e;

    /* renamed from: f */
    public int f440936f;

    /* renamed from: g */
    public String f440937g;

    /* renamed from: h */
    public int f440938h;

    /* renamed from: i */
    public String f440939i;

    /* renamed from: j */
    public int f440940j;

    /* renamed from: k */
    public long f440941k;

    /* renamed from: l */
    public long f440942l;

    public static String a() {
        return String.format("%s_%s", w1.s(), Long.valueOf(System.currentTimeMillis()));
    }

    public static int c(int i16) {
        if (i16 == 3) {
            return 6;
        }
        if (i16 == 5) {
            return 2;
        }
        if (i16 == 6) {
            return 8;
        }
        if (i16 == 7) {
            return 4;
        }
        if (i16 == 8) {
            return 3;
        }
        if (i16 == 17) {
            return 5;
        }
        if (i16 == 18) {
            return 7;
        }
        switch (i16) {
            case 20:
                return 10;
            case 21:
                return 1;
            case 22:
                return 9;
            default:
                return 0;
        }
    }

    public void b() {
        String.format("zst, 15488 on report, actionType %s, subScene %s, scene %s, actionTime %s, query %s, tabId %s, searchId:%s, searchCost:%s, localPosition %s, localResultCount %s", Integer.valueOf(this.f440931a), Integer.valueOf(this.f440932b), Integer.valueOf(this.f440933c), Integer.valueOf(this.f440934d), this.f440935e, Integer.valueOf(this.f440936f), this.f440937g, Integer.valueOf(this.f440938h), this.f440939i, Integer.valueOf(this.f440940j));
        g0.INSTANCE.c(15488, Integer.valueOf(this.f440931a), Integer.valueOf(this.f440932b), Integer.valueOf(this.f440933c), 0, Integer.valueOf(this.f440934d), this.f440935e, 0L, Integer.valueOf(this.f440936f), this.f440937g, Integer.valueOf(this.f440938h), "0", this.f440939i, 0, Integer.valueOf(this.f440940j), "0");
    }

    public boolean d(xl0 xl0Var) {
        if (xl0Var == null) {
            return false;
        }
        this.f440936f = xl0Var.f414449f;
        this.f440933c = xl0Var.f414447d;
        this.f440932b = xl0Var.f414448e;
        this.f440939i = xl0Var.f414450g;
        this.f440940j = xl0Var.f414451h;
        this.f440935e = xl0Var.f414452i;
        return true;
    }

    public boolean e(xl0 xl0Var) {
        if (xl0Var == null) {
            return false;
        }
        xl0Var.f414449f = this.f440936f;
        xl0Var.f414447d = this.f440933c;
        xl0Var.f414448e = this.f440932b;
        xl0Var.f414450g = this.f440939i;
        xl0Var.f414451h = this.f440940j;
        xl0Var.f414452i = this.f440935e;
        return true;
    }
}
