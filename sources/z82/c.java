package z82;

import ae2.s;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.trtc.TRTCCloudDef;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes14.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f442795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f442796e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f442797f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f442798g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TRTCCloudDef.TRTCAudioFrame f442799h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f442800i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i16, boolean z16, boolean z17, s sVar, TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame, String str) {
        super(0);
        this.f442795d = i16;
        this.f442796e = z16;
        this.f442797f = z17;
        this.f442798g = sVar;
        this.f442799h = tRTCAudioFrame;
        this.f442800i = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ShareConstants.RES_PATH, this.f442795d);
        jSONObject.put("noteEmpty", this.f442796e);
        jSONObject.put("lyricEmpty", this.f442797f);
        jSONObject.put(DownloadInfo.UID, this.f442798g.f2682a);
        TRTCCloudDef.TRTCAudioFrame tRTCAudioFrame = this.f442799h;
        jSONObject.put("sampleRate", tRTCAudioFrame != null ? tRTCAudioFrame.sampleRate : 0);
        jSONObject.put("channel", tRTCAudioFrame != null ? tRTCAudioFrame.channel : 0);
        jSONObject.put(oa.b.SOURCE, this.f442800i);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }
}
