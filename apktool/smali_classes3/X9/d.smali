.class public final LX9/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LX9/c;


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Lx8/n;

.field private final c:Lx8/n;

.field private final d:Lx8/n;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lx8/n;Lx8/n;Lx8/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LX9/d;->a:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LX9/d;->b:Lx8/n;

    .line 4
    iput-object p3, p0, LX9/d;->c:Lx8/n;

    .line 5
    iput-object p4, p0, LX9/d;->d:Lx8/n;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lx8/n;Lx8/n;Lx8/n;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LX9/d;-><init>(Ljava/lang/Object;Lx8/n;Lx8/n;Lx8/n;)V

    return-void
.end method
