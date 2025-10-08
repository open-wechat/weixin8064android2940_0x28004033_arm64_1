package yj;

/* loaded from: classes9.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f437126d;

    /* renamed from: e, reason: collision with root package name */
    public int f437127e;

    /* renamed from: f, reason: collision with root package name */
    public String f437128f;

    /* renamed from: g, reason: collision with root package name */
    public int f437129g;

    /* renamed from: h, reason: collision with root package name */
    public String f437130h;

    /* renamed from: i, reason: collision with root package name */
    public String f437131i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f437132m;

    /* renamed from: n, reason: collision with root package name */
    public int f437133n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f437134o;

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f437126d;
            if (str == null) {
                throw new gl5.b("Not all required fields were included: apkMd5");
            }
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f437127e);
            String str2 = this.f437128f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f437129g);
            String str3 = this.f437130h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f437131i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.a(7, this.f437132m);
            aVar.e(8, this.f437133n);
            aVar.a(9, this.f437134o);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f437126d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f437127e);
            String str6 = this.f437128f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            int iE = iJ + gl5.a.e(4, this.f437129g);
            String str7 = this.f437130h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f437131i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            return iE + gl5.a.a(7, this.f437132m) + gl5.a.e(8, this.f437133n) + gl5.a.a(9, this.f437134o);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            if (this.f437126d != null) {
                return 0;
            }
            throw new gl5.b("Not all required fields were included: apkMd5");
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cVar.f437126d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cVar.f437127e = aVar3.g(iIntValue);
                return 0;
            case 3:
                cVar.f437128f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cVar.f437129g = aVar3.g(iIntValue);
                return 0;
            case 5:
                cVar.f437130h = aVar3.k(iIntValue);
                return 0;
            case 6:
                cVar.f437131i = aVar3.k(iIntValue);
                return 0;
            case 7:
                cVar.f437132m = aVar3.c(iIntValue);
                return 0;
            case 8:
                cVar.f437133n = aVar3.g(iIntValue);
                return 0;
            case 9:
                cVar.f437134o = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
