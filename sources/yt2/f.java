package yt2;

/* loaded from: classes2.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f439395d;

    /* renamed from: e, reason: collision with root package name */
    public String f439396e;

    /* renamed from: f, reason: collision with root package name */
    public int f439397f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(Integer.valueOf(this.f439395d), Integer.valueOf(fVar2.f439395d)) && oy0.f.a(this.f439396e, fVar2.f439396e) && oy0.f.a(Integer.valueOf(this.f439397f), Integer.valueOf(fVar2.f439397f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f439395d);
            String str = this.f439396e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f439397f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f439395d) + 0;
            String str2 = this.f439396e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.e(3, this.f439397f);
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fVar.f439395d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            fVar.f439396e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        fVar.f439397f = aVar3.g(iIntValue);
        return 0;
    }
}
