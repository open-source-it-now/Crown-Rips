.class LA9/q;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LA9/m;

.field private final b:Lf9/h;


# direct methods
.method public constructor <init>(LA9/m;Lf9/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA9/q;->a:LA9/m;

    .line 5
    .line 6
    iput-object p2, p0, LA9/q;->b:Lf9/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LA9/q;->a:LA9/m;

    .line 2
    .line 3
    iget-object p0, p0, LA9/q;->b:Lf9/h;

    .line 4
    .line 5
    invoke-static {v0, p0}, LA9/m$c;->c(LA9/m;Lf9/h;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
