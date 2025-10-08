package yh;

import org.json.JSONObject;

/* loaded from: classes11.dex */
public class d0 {

    /* renamed from: a, reason: collision with root package name */
    public int f436676a;

    /* renamed from: b, reason: collision with root package name */
    public String f436677b;

    /* renamed from: c, reason: collision with root package name */
    public String f436678c;

    /* renamed from: d, reason: collision with root package name */
    public JSONObject f436679d;

    /* renamed from: e, reason: collision with root package name */
    public xh.b f436680e;

    public d0(int i16) {
        this.f436676a = i16;
    }

    public String toString() {
        JSONObject jSONObject = this.f436679d;
        return String.format("tag[%s]type[%d];key[%s];content[%s]", this.f436677b, Integer.valueOf(this.f436676a), this.f436678c, jSONObject != null ? jSONObject.toString() : "");
    }
}
