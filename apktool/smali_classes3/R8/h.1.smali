.class public abstract LR8/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lb9/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR8/h$a;
    }
.end annotation


# static fields
.field public static final b:LR8/h$a;


# instance fields
.field private final a:Lk9/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LR8/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LR8/h$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LR8/h;->b:LR8/h$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lk9/f;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LR8/h;->a:Lk9/f;

    return-void
.end method

.method public synthetic constructor <init>(Lk9/f;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LR8/h;-><init>(Lk9/f;)V

    return-void
.end method


# virtual methods
.method public getName()Lk9/f;
    .locals 0

    .line 1
    iget-object p0, p0, LR8/h;->a:Lk9/f;

    .line 2
    .line 3
    return-object p0
.end method
