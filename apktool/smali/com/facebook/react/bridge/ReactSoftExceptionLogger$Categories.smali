.class public final Lcom/facebook/react/bridge/ReactSoftExceptionLogger$Categories;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/bridge/ReactSoftExceptionLogger;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Categories"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/facebook/react/bridge/ReactSoftExceptionLogger$Categories;",
        "",
        "<init>",
        "()V",
        "RVG_ADD_CHILDREN_FOR_ACCESSIBILITY",
        "",
        "RVG_IS_VIEW_CLIPPED",
        "RVG_ON_VIEW_REMOVED",
        "CLIPPING_PROHIBITED_VIEW",
        "SOFT_ASSERTIONS",
        "SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final CLIPPING_PROHIBITED_VIEW:Ljava/lang/String; = "ReactClippingProhibitedView"

.field public static final INSTANCE:Lcom/facebook/react/bridge/ReactSoftExceptionLogger$Categories;

.field public static final RVG_ADD_CHILDREN_FOR_ACCESSIBILITY:Ljava/lang/String; = "ReactViewGroup.addChildrenForAccessibility"

.field public static final RVG_IS_VIEW_CLIPPED:Ljava/lang/String; = "ReactViewGroup.isViewClipped"

.field public static final RVG_ON_VIEW_REMOVED:Ljava/lang/String; = "ReactViewGroup.onViewRemoved"

.field public static final SOFT_ASSERTIONS:Ljava/lang/String; = "SoftAssertions"

.field public static final SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE:Ljava/lang/String; = "SurfaceMountingManager:MissingViewState"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/bridge/ReactSoftExceptionLogger$Categories;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger$Categories;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/facebook/react/bridge/ReactSoftExceptionLogger$Categories;->INSTANCE:Lcom/facebook/react/bridge/ReactSoftExceptionLogger$Categories;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
