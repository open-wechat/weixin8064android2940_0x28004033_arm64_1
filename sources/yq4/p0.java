package yq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class p0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f438797d;

    /* renamed from: e, reason: collision with root package name */
    public q0 f438798e;

    /* renamed from: f, reason: collision with root package name */
    public long f438799f;

    /* renamed from: g, reason: collision with root package name */
    public String f438800g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) fVar;
        return oy0.f.a(this.f438797d, p0Var.f438797d) && oy0.f.a(this.f438798e, p0Var.f438798e) && oy0.f.a(Long.valueOf(this.f438799f), Long.valueOf(p0Var.f438799f)) && oy0.f.a(this.f438800g, p0Var.f438800g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f438797d;
            if (str != null) {
                aVar.j(1, str);
            }
            q0 q0Var = this.f438798e;
            if (q0Var != null) {
                aVar.i(2, q0Var.computeSize());
                this.f438798e.writeFields(aVar);
            }
            aVar.h(3, this.f438799f);
            String str2 = this.f438800g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f438797d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            q0 q0Var2 = this.f438798e;
            if (q0Var2 != null) {
                iJ += gl5.a.i(2, q0Var2.computeSize());
            }
            int iH = iJ + gl5.a.h(3, this.f438799f);
            String str4 = this.f438800g;
            return str4 != null ? iH + gl5.a.j(4, str4) : iH;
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
        p0 p0Var = (p0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p0Var.f438797d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                p0Var.f438799f = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            p0Var.f438800g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            q0 q0Var3 = new q0();
            if (bArr != null && bArr.length > 0) {
                q0Var3.parseFrom(bArr);
            }
            p0Var.f438798e = q0Var3;
        }
        return 0;
    }
}
