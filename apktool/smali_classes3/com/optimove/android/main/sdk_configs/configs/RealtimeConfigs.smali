.class public Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private realtimeGateway:Ljava/lang/String;

.field private realtimeToken:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;->realtimeToken:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;->realtimeGateway:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;->realtimeGateway:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;->realtimeGateway:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public c(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/configs/RealtimeConfigs;->realtimeToken:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
