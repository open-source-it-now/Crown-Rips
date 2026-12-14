.class public Lk6/e;
.super Lk6/d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk6/g;


# static fields
.field private static final c:Ljava/lang/String; = "k6.e"


# instance fields
.field private final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/optimove/android/optimobile/PushMessage;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lk6/d;-><init>(Lcom/optimove/android/optimobile/PushMessage;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lk6/e;->b:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method protected b()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lk6/e;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getData()Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    .line 1
    invoke-super {p0}, Lk6/d;->getData()Lcom/facebook/react/bridge/WritableMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lk6/e;->b:Ljava/lang/String;

    .line 6
    .line 7
    const-string v1, "actionId"

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, v1, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putNull(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public getEventType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "push.opened"

    .line 2
    .line 3
    return-object p0
.end method
