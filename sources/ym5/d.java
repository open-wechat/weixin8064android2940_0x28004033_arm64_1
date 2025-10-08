package ym5;

/* loaded from: classes6.dex */
public class d extends e {

    /* renamed from: c, reason: collision with root package name */
    public String[] f437875c;

    public String a(int i16) {
        Object obj;
        Object obj2 = null;
        h hVar = this.f437877b;
        if (i16 >= 256) {
            g[] gVarArr = hVar.f437886a;
            g gVar = gVarArr[(Integer.MAX_VALUE & i16) % gVarArr.length];
            while (true) {
                if (gVar == null) {
                    break;
                }
                if (gVar.f437883a == i16) {
                    obj2 = gVar.f437884b;
                    break;
                }
                gVar = gVar.f437885c;
            }
            return (String) obj2;
        }
        if (this.f437875c == null) {
            this.f437875c = new String[256];
            for (int i17 = 0; i17 < 256; i17++) {
                String[] strArr = this.f437875c;
                g[] gVarArr2 = hVar.f437886a;
                g gVar2 = gVarArr2[(i17 & Integer.MAX_VALUE) % gVarArr2.length];
                while (true) {
                    if (gVar2 == null) {
                        obj = null;
                        break;
                    }
                    if (gVar2.f437883a == i17) {
                        obj = gVar2.f437884b;
                        break;
                    }
                    gVar2 = gVar2.f437885c;
                }
                strArr[i17] = (String) obj;
            }
        }
        return this.f437875c[i16];
    }
}
