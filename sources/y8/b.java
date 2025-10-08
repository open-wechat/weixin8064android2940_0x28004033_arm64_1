package y8;

/* loaded from: classes15.dex */
public abstract class b extends e8.j implements e {
    public b(String str) {
        super(new i[2], new j[2]);
        int i16 = this.f219628g;
        e8.g[] gVarArr = this.f219626e;
        j9.a.d(i16 == gVarArr.length);
        for (e8.g gVar : gVarArr) {
            gVar.n(1024);
        }
    }

    @Override // y8.e
    public void b(long j16) {
    }

    public abstract d f(byte[] bArr, int i16, boolean z16);
}
