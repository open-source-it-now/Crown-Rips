.class public Lcom/optimove/android/optistream/OptistreamEvent;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/optimove/android/optistream/OptistreamEvent$b;,
        Lcom/optimove/android/optistream/OptistreamEvent$m;,
        Lcom/optimove/android/optistream/OptistreamEvent$i;,
        Lcom/optimove/android/optistream/OptistreamEvent$d;,
        Lcom/optimove/android/optistream/OptistreamEvent$g;,
        Lcom/optimove/android/optistream/OptistreamEvent$h;,
        Lcom/optimove/android/optistream/OptistreamEvent$k;,
        Lcom/optimove/android/optistream/OptistreamEvent$l;,
        Lcom/optimove/android/optistream/OptistreamEvent$j;,
        Lcom/optimove/android/optistream/OptistreamEvent$e;,
        Lcom/optimove/android/optistream/OptistreamEvent$f;,
        Lcom/optimove/android/optistream/OptistreamEvent$c;
    }
.end annotation


# instance fields
.field private category:Ljava/lang/String;
    .annotation runtime LB5/c;
        value = "category"
    .end annotation
.end field

.field private context:Ljava/util/Map;
    .annotation runtime LB5/c;
        value = "context"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private metadata:Lcom/optimove/android/optistream/OptistreamEvent$m;
    .annotation runtime LB5/c;
        value = "metadata"
    .end annotation
.end field

.field private name:Ljava/lang/String;
    .annotation runtime LB5/c;
        value = "event"
    .end annotation
.end field

.field private origin:Ljava/lang/String;
    .annotation runtime LB5/c;
        value = "origin"
    .end annotation
.end field

.field private tenantId:I
    .annotation runtime LB5/c;
        value = "tenant"
    .end annotation
.end field

.field private timestamp:Ljava/lang/String;
    .annotation runtime LB5/c;
        value = "timestamp"
    .end annotation
.end field

.field private userId:Ljava/lang/String;
    .annotation runtime LB5/c;
        value = "customer"
    .end annotation
.end field

.field private visitorId:Ljava/lang/String;
    .annotation runtime LB5/c;
        value = "visitor"
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lcom/optimove/android/optistream/OptistreamEvent$b;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Lcom/optimove/android/optistream/OptistreamEvent$b;->j(Lcom/optimove/android/optistream/OptistreamEvent$b;)I

    move-result v0

    iput v0, p0, Lcom/optimove/android/optistream/OptistreamEvent;->tenantId:I

    .line 4
    invoke-static {p1}, Lcom/optimove/android/optistream/OptistreamEvent$b;->k(Lcom/optimove/android/optistream/OptistreamEvent$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optistream/OptistreamEvent;->category:Ljava/lang/String;

    .line 5
    invoke-static {p1}, Lcom/optimove/android/optistream/OptistreamEvent$b;->l(Lcom/optimove/android/optistream/OptistreamEvent$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optistream/OptistreamEvent;->name:Ljava/lang/String;

    .line 6
    invoke-static {p1}, Lcom/optimove/android/optistream/OptistreamEvent$b;->m(Lcom/optimove/android/optistream/OptistreamEvent$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optistream/OptistreamEvent;->origin:Ljava/lang/String;

    .line 7
    invoke-static {p1}, Lcom/optimove/android/optistream/OptistreamEvent$b;->n(Lcom/optimove/android/optistream/OptistreamEvent$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optistream/OptistreamEvent;->userId:Ljava/lang/String;

    .line 8
    invoke-static {p1}, Lcom/optimove/android/optistream/OptistreamEvent$b;->o(Lcom/optimove/android/optistream/OptistreamEvent$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optistream/OptistreamEvent;->visitorId:Ljava/lang/String;

    .line 9
    invoke-static {p1}, Lcom/optimove/android/optistream/OptistreamEvent$b;->p(Lcom/optimove/android/optistream/OptistreamEvent$b;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optistream/OptistreamEvent;->timestamp:Ljava/lang/String;

    .line 10
    invoke-static {p1}, Lcom/optimove/android/optistream/OptistreamEvent$b;->q(Lcom/optimove/android/optistream/OptistreamEvent$b;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lcom/optimove/android/optistream/OptistreamEvent;->context:Ljava/util/Map;

    .line 11
    invoke-static {p1}, Lcom/optimove/android/optistream/OptistreamEvent$b;->r(Lcom/optimove/android/optistream/OptistreamEvent$b;)Lcom/optimove/android/optistream/OptistreamEvent$m;

    move-result-object p1

    iput-object p1, p0, Lcom/optimove/android/optistream/OptistreamEvent;->metadata:Lcom/optimove/android/optistream/OptistreamEvent$m;

    return-void
.end method

.method synthetic constructor <init>(Lcom/optimove/android/optistream/OptistreamEvent$b;Lcom/optimove/android/optistream/OptistreamEvent$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/optimove/android/optistream/OptistreamEvent;-><init>(Lcom/optimove/android/optistream/OptistreamEvent$b;)V

    return-void
.end method

.method public static a()Lcom/optimove/android/optistream/OptistreamEvent$i;
    .locals 2

    .line 1
    new-instance v0, Lcom/optimove/android/optistream/OptistreamEvent$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/optimove/android/optistream/OptistreamEvent$b;-><init>(Lcom/optimove/android/optistream/OptistreamEvent$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public b()Lcom/optimove/android/optistream/OptistreamEvent$m;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optistream/OptistreamEvent;->metadata:Lcom/optimove/android/optistream/OptistreamEvent$m;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optistream/OptistreamEvent;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
