.class public final LX9/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LX9/a;


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Lx8/n;

.field private final c:Lx8/n;

.field private final d:Lx8/n;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lx8/n;Lx8/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LX9/b;->a:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LX9/b;->b:Lx8/n;

    .line 4
    iput-object p3, p0, LX9/b;->c:Lx8/n;

    .line 5
    invoke-static {}, LX9/f;->a()Lx8/n;

    move-result-object p1

    iput-object p1, p0, LX9/b;->d:Lx8/n;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lx8/n;Lx8/n;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LX9/b;-><init>(Ljava/lang/Object;Lx8/n;Lx8/n;)V

    return-void
.end method
