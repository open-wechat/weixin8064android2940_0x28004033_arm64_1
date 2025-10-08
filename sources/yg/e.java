package yg;

/* loaded from: classes11.dex */
public class e extends o2 {
    public e(f fVar, f fVar2, f fVar3) {
        super(fVar2, fVar3);
    }

    @Override // yg.o2
    public d3 a() {
        int i16;
        int i17;
        f fVar = new f();
        f fVar2 = (f) this.f436475b;
        fVar.f436364d = fVar2.f436364d;
        fVar.f436365e = fVar2.f436365e;
        long j16 = fVar2.f436366f;
        f fVar3 = (f) this.f436474a;
        fVar.f436366f = j16 - fVar3.f436366f;
        fVar.f436367g = p2.a(fVar3.f436367g, fVar2.f436367g);
        fVar.f436371k = fVar2.f436371k;
        int i18 = fVar3.f436368h;
        if (i18 == 1 || (i17 = fVar2.f436368h) == 1) {
            fVar.f436368h = 1;
        } else if (i18 == 3 && i17 == 3) {
            fVar.f436368h = 3;
        } else {
            fVar.f436368h = 2;
        }
        int i19 = fVar3.f436369i;
        if (i19 == 1 || (i16 = fVar2.f436369i) == 1) {
            fVar.f436369i = 1;
        } else if (i19 == 3 && i16 == 3) {
            fVar.f436369i = 3;
        } else if (i19 == 4 && i16 == 4) {
            fVar.f436369i = 3;
        } else {
            fVar.f436369i = 2;
        }
        fVar.f436370j = fVar2.f436370j;
        return fVar;
    }
}
