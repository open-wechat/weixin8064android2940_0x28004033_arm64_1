package yy4;

import fs2.q;
import fs2.w;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final xy4.a f440601a;

    /* renamed from: b, reason: collision with root package name */
    public xy4.b f440602b;

    /* renamed from: c, reason: collision with root package name */
    public String f440603c;

    /* renamed from: d, reason: collision with root package name */
    public String f440604d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f440605e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f440606f;

    /* renamed from: g, reason: collision with root package name */
    public final String f440607g;

    /* renamed from: h, reason: collision with root package name */
    public String f440608h;

    /* renamed from: i, reason: collision with root package name */
    public final long f440609i;

    /* renamed from: j, reason: collision with root package name */
    public final w f440610j;

    /* renamed from: k, reason: collision with root package name */
    public final q f440611k;

    /* renamed from: l, reason: collision with root package name */
    public final long f440612l;

    public h(xy4.a aVar, xy4.b bVar, String str, String str2, CharSequence charSequence, CharSequence charSequence2, String str3, String str4, long j16, w wVar, q qVar, long j17, int i16, kotlin.jvm.internal.i iVar) {
        xy4.a resultType = (i16 & 1) != 0 ? xy4.a.f428390e : aVar;
        xy4.b msgType = (i16 & 2) != 0 ? xy4.b.f428395e : bVar;
        String str5 = (i16 & 4) != 0 ? "" : str;
        String str6 = (i16 & 8) != 0 ? "" : str2;
        CharSequence charSequence3 = (i16 & 16) != 0 ? "" : charSequence;
        CharSequence charSequence4 = (i16 & 32) != 0 ? "" : charSequence2;
        String str7 = (i16 & 64) != 0 ? "" : str3;
        String str8 = (i16 & 128) == 0 ? str4 : "";
        w wVar2 = (i16 & 512) != 0 ? null : wVar;
        q qVar2 = (i16 & 1024) == 0 ? qVar : null;
        long j18 = (i16 & 2048) != 0 ? 0L : j17;
        o.g(resultType, "resultType");
        o.g(msgType, "msgType");
        this.f440601a = resultType;
        this.f440602b = msgType;
        this.f440603c = str5;
        this.f440604d = str6;
        this.f440605e = charSequence3;
        this.f440606f = charSequence4;
        this.f440607g = str7;
        this.f440608h = str8;
        this.f440609i = j16;
        this.f440610j = wVar2;
        this.f440611k = qVar2;
        this.f440612l = j18;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof h)) {
            return super.equals(obj);
        }
        return this.f440609i == ((h) obj).f440609i;
    }

    public int hashCode() {
        int iHashCode = ((this.f440601a.hashCode() * 31) + this.f440602b.hashCode()) * 31;
        String str = this.f440603c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f440604d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CharSequence charSequence = this.f440605e;
        int iHashCode4 = (iHashCode3 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.f440606f;
        int iHashCode5 = (iHashCode4 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        String str3 = this.f440607g;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f440608h;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + Long.hashCode(this.f440609i)) * 31;
        w wVar = this.f440610j;
        int iHashCode8 = (iHashCode7 + (wVar == null ? 0 : wVar.hashCode())) * 31;
        q qVar = this.f440611k;
        return ((iHashCode8 + (qVar != null ? qVar.hashCode() : 0)) * 31) + Long.hashCode(this.f440612l);
    }

    public String toString() {
        return "FTSMultiResultAllResultItemBean(resultType=" + this.f440601a + ", msgType=" + this.f440602b + ", userName=" + this.f440603c + ", nickName=" + this.f440604d + ", content=" + ((Object) this.f440605e) + ", time=" + ((Object) this.f440606f) + ", imagePath=" + this.f440607g + ", talker=" + this.f440608h + ", msgId=" + this.f440609i + ", matchInfo=" + this.f440610j + ", ftsQuery=" + this.f440611k + ", timeStamp=" + this.f440612l + ')';
    }
}
