package yt2;

/* loaded from: classes8.dex */
public class u extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f439484d;

    /* renamed from: e, reason: collision with root package name */
    public String f439485e;

    /* renamed from: f, reason: collision with root package name */
    public String f439486f;

    /* renamed from: g, reason: collision with root package name */
    public int f439487g;

    /* renamed from: h, reason: collision with root package name */
    public int f439488h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f439489i;

    /* renamed from: m, reason: collision with root package name */
    public int f439490m;

    /* renamed from: n, reason: collision with root package name */
    public long f439491n;

    /* renamed from: o, reason: collision with root package name */
    public int f439492o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u)) {
            return false;
        }
        u uVar = (u) fVar;
        return oy0.f.a(Integer.valueOf(this.f439484d), Integer.valueOf(uVar.f439484d)) && oy0.f.a(this.f439485e, uVar.f439485e) && oy0.f.a(this.f439486f, uVar.f439486f) && oy0.f.a(Integer.valueOf(this.f439487g), Integer.valueOf(uVar.f439487g)) && oy0.f.a(Integer.valueOf(this.f439488h), Integer.valueOf(uVar.f439488h)) && oy0.f.a(Boolean.valueOf(this.f439489i), Boolean.valueOf(uVar.f439489i)) && oy0.f.a(Integer.valueOf(this.f439490m), Integer.valueOf(uVar.f439490m)) && oy0.f.a(Long.valueOf(this.f439491n), Long.valueOf(uVar.f439491n)) && oy0.f.a(Integer.valueOf(this.f439492o), Integer.valueOf(uVar.f439492o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f439484d);
            String str = this.f439485e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f439486f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f439487g);
            aVar.e(5, this.f439488h);
            aVar.a(6, this.f439489i);
            aVar.e(7, this.f439490m);
            aVar.h(8, this.f439491n);
            aVar.e(9, this.f439492o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f439484d) + 0;
            String str3 = this.f439485e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f439486f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            return iE + gl5.a.e(4, this.f439487g) + gl5.a.e(5, this.f439488h) + gl5.a.a(6, this.f439489i) + gl5.a.e(7, this.f439490m) + gl5.a.h(8, this.f439491n) + gl5.a.e(9, this.f439492o);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        u uVar = (u) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                uVar.f439484d = aVar3.g(iIntValue);
                return 0;
            case 2:
                uVar.f439485e = aVar3.k(iIntValue);
                return 0;
            case 3:
                uVar.f439486f = aVar3.k(iIntValue);
                return 0;
            case 4:
                uVar.f439487g = aVar3.g(iIntValue);
                return 0;
            case 5:
                uVar.f439488h = aVar3.g(iIntValue);
                return 0;
            case 6:
                uVar.f439489i = aVar3.c(iIntValue);
                return 0;
            case 7:
                uVar.f439490m = aVar3.g(iIntValue);
                return 0;
            case 8:
                uVar.f439491n = aVar3.i(iIntValue);
                return 0;
            case 9:
                uVar.f439492o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
