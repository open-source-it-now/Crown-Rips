.class public Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private maxNumberOfParameters:I

.field private optitrackEndpoint:Ljava/lang/String;

.field private siteId:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->maxNumberOfParameters:I

    .line 2
    .line 3
    return p0
.end method

.method public b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->optitrackEndpoint:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public c(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->maxNumberOfParameters:I

    .line 2
    .line 3
    return-void
.end method

.method public d(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->optitrackEndpoint:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public e(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/optimove/android/main/sdk_configs/configs/OptitrackConfigs;->siteId:I

    .line 2
    .line 3
    return-void
.end method
