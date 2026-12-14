.class public final Lcom/optimove/android/optistream/OptistreamEvent$m;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optistream/OptistreamEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "m"
.end annotation


# instance fields
.field private a:Z
    .annotation runtime LB5/c;
        value = "realtime"
    .end annotation
.end field

.field private b:J
    .annotation runtime LB5/c;
        value = "firstVisitorDate"
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation runtime LB5/c;
        value = "eventId"
    .end annotation
.end field

.field private d:Ljava/lang/String;
    .annotation runtime LB5/c;
        value = "sdk_platform"
    .end annotation
.end field

.field private e:Ljava/lang/String;
    .annotation runtime LB5/c;
        value = "sdk_version"
    .end annotation
.end field

.field private f:Ljava/lang/String;
    .annotation runtime LB5/c;
        value = "requestId"
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/optimove/android/optistream/OptistreamEvent$m;->a:Z

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/optimove/android/optistream/OptistreamEvent$m;->b:J

    .line 7
    .line 8
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/optimove/android/optistream/OptistreamEvent$m;->c:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p4, p0, Lcom/optimove/android/optistream/OptistreamEvent$m;->d:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p5, p0, Lcom/optimove/android/optistream/OptistreamEvent$m;->e:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p6, p0, Lcom/optimove/android/optistream/OptistreamEvent$m;->f:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/optimove/android/optistream/OptistreamEvent$m;->a:Z

    .line 2
    .line 3
    return p0
.end method
