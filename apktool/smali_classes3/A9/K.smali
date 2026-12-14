.class LA9/K;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LA9/w$c;

.field private final b:LA9/w;


# direct methods
.method public constructor <init>(LA9/w$c;LA9/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA9/K;->a:LA9/w$c;

    .line 5
    .line 6
    iput-object p2, p0, LA9/K;->b:LA9/w;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LA9/K;->a:LA9/w$c;

    .line 2
    .line 3
    iget-object p0, p0, LA9/K;->b:LA9/w;

    .line 4
    .line 5
    invoke-static {v0, p0}, LA9/w$c;->k(LA9/w$c;LA9/w;)Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
