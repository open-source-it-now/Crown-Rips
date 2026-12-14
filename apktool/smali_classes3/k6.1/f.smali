.class public Lk6/f;
.super Lk6/d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk6/g;


# static fields
.field private static final b:Ljava/lang/String; = "k6.f"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/optimove/android/optimobile/PushMessage;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lk6/d;-><init>(Lcom/optimove/android/optimobile/PushMessage;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method protected b()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lk6/f;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getEventType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "push.received"

    .line 2
    .line 3
    return-object p0
.end method
