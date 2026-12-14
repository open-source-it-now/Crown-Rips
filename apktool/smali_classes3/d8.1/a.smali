.class public final Ld8/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:Ld8/a;

.field private static b:Ljava/lang/ref/WeakReference;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ld8/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ld8/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ld8/a;->a:Ld8/a;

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


# virtual methods
.method public final a()Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    sget-object p0, Ld8/a;->b:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Ljava/lang/ref/WeakReference;)V
    .locals 0

    .line 1
    sput-object p1, Ld8/a;->b:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-void
.end method
