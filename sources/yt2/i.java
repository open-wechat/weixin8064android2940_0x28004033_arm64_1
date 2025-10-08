package yt2;

/* loaded from: classes4.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f439426d;

    /* renamed from: e, reason: collision with root package name */
    public int f439427e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f439428f;

    /* renamed from: g, reason: collision with root package name */
    public int f439429g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(this.f439426d, iVar.f439426d) && oy0.f.a(Integer.valueOf(this.f439427e), Integer.valueOf(iVar.f439427e)) && oy0.f.a(Boolean.valueOf(this.f439428f), Boolean.valueOf(iVar.f439428f)) && oy0.f.a(Integer.valueOf(this.f439429g), Integer.valueOf(iVar.f439429g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f439426d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f439427e);
            aVar.a(3, this.f439428f);
            aVar.e(4, this.f439429g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f439426d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f439427e) + gl5.a.a(3, this.f439428f) + gl5.a.e(4, this.f439429g);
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
        i iVar = (i) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            iVar.f439426d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            iVar.f439427e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            iVar.f439428f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        iVar.f439429g = aVar3.g(iIntValue);
        return 0;
    }
}
