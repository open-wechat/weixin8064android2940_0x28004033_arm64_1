package y71;

import com.tencent.tav.decoder.EncoderWriter;

/* loaded from: classes14.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public String f432700a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f432701b = 600000;

    /* renamed from: c, reason: collision with root package name */
    public int f432702c = 44100;

    /* renamed from: d, reason: collision with root package name */
    public int f432703d = 2;

    /* renamed from: e, reason: collision with root package name */
    public String f432704e = "pcm";

    /* renamed from: f, reason: collision with root package name */
    public int f432705f = EncoderWriter.OUTPUT_AUDIO_BIT_RATE;

    /* renamed from: g, reason: collision with root package name */
    public double f432706g = 0.0d;

    public String toString() {
        return "RecordParams{filePath='" + this.f432700a + "', duration=" + this.f432701b + ", sampleRate=" + this.f432702c + ", numberOfChannels=" + this.f432703d + ", format='" + this.f432704e + "', encodeBitRate=" + this.f432705f + ", frameSize=" + this.f432706g + ", audioSource=" + e.MIC + '}';
    }
}
