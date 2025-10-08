package zu4;

/* loaded from: classes.dex */
public final class c implements lt4.o {
    @Override // lt4.n
    public String c() {
        return " case when length(conRemarkPYFull) > 0 then upper(conRemarkPYFull)  else upper(quanPin) end asc,  case when length(conRemark) > 0 then upper(conRemark)  else upper(quanPin) end asc,  upper(quanPin) asc,  upper(nickname) asc,  upper(username) asc ";
    }
}
