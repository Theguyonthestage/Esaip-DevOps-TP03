# TP 02 — Comprendre les zones Git

* Je veux notter que j'avais déjà fait ce TP mais je recommence afin de continuer vers TP 3 avec un fichier plus propre*

* Coté Prérequis - j'avais déjà git installé, donc je saute sur TP 2*

# 1 — Un dépôt neuf
## 1.
* Dans un dossier inventaire, je mis le contenu donné par professeur. je lance mon projet là. J'ai le dossier .idea, le dossier src avec App.java, Journal.md, pom.xml, README.md*

```
Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire
$ git init
Initialized empty Git repository in C:/Users/Toshiba/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire/.git/

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master

No commits yet

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .idea/
        Journal.md
        README.md
        pom.xml
        src/

nothing added to commit but untracked files present (use "git add" to track)
```
*  src/ est notté avec un / pour dire que c'est un dossier pas un fichier. *
## 2.
``` 
/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ ls -a .git
.  ..  HEAD  config  description  hooks  info  objects  refs
```
# 2 — Le trajet d'un fichier, prédit puis vérifié
## 3. 

* git status va di qu'il y a des untracked files. Rien est indexé *
```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master

No commits yet

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .idea/
        JournalNovembre.md
        README.md
        pom.xml
        src/

nothing added to commit but untracked files present (use "git add" to track)
```

## 4. - git add README.md. git status.

* je prevois que README.md deviendra staged/unmodified *

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git add README.md
warning: in the working copy of 'README.md', LF will be replaced by CRLF the next time Git touches it

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master

No commits yet

Changes to be committed:
  (use "git rm --cached <file>..." to unstage)
        new file:   README.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .idea/
        JournalNovembre.md
        pom.xml
        src/


Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status -s
A  README.md
?? .idea/
?? JournalNovembre.md
?? pom.xml
?? src/
```

* indexé - A = pour Added. (c'est tracqué ) *

## 5. Modifiez README.md sans refaire git add. git status. Combien de fois README.md apparaît-il, et dans quelles sections ? C'est le passage que la salle trouve le plus déroutant : prenez le temps de l'écrire.

* je prevois qu'il sera staged/modified. Don avec  un git status -s, je verrai deux lettres à côté de README.md *

* README.md va aparaitre seulement une fois je crois *

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master

No commits yet

Changes to be committed:
  (use "git rm --cached <file>..." to unstage)
        new file:   README.md

Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   README.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .idea/
        JournalNovembre.md
        pom.xml
        src/
        
        
        
        

```

* Apres git status je vois que README.md apparaît 2 fois dans changes to be committed and changes not staged for commit *

## 6. git commit -m "Ajoute le README". git status. Que reste-t-il ?
* ça va changer le index de README seulement - il est le seul fichier staged to be committed.
* Autre fichiers sont unrracked *

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit -m "Ajoute le README"
[master (root-commit) e820bca] Ajoute le README
 1 file changed, 11 insertions(+)
 create mode 100644 README.md

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   README.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .idea/
        JournalNovembre.md
        pom.xml
        src/

no changes added to commit (use "git add" and/or "git commit -a")

~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status -s
 M README.md
?? .idea/
?? JournalNovembre.md
?? pom.xml
?? src/

```

* il est indiqué que le README est modifié. donc le readme qui est dans le commit c'est le readme qui est avant que j'ai ecrit dans ce fichier.*


## 7. git add README.md puis git commit -m "Complète le README". git status.
* add readme va ajouter la version de readme qui était modifiée. commit va lui faire le snapshot. status -s va montrer aucun index à côté de README.*

``` 
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git add README.md
warning: in the working copy of 'README.md', LF will be replaced by CRLF the next time Git touches it

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit -m "Complète le README"
[master 52816ff] Complète le README
 1 file changed, 1 insertion(+)

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .idea/
        JournalNovembre.md
        pom.xml
        src/

nothing added to commit but untracked files present (use "git add" to track)

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status -s
?? .idea/
?? JournalNovembre.md
?? pom.xml
?? src/
```

* README n apparaisse pas du tout dans git status -s. Seulement les fichiers non trackés sont là *

# 3 — La vue courte

## 8. Mettez le dépôt dans cet état : pom.xml indexé, README.md modifié après indexation, src/App.java jamais indexé. Lancez git status -s.

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git add pom.xml
warning: in the working copy of 'pom.xml', LF will be replaced by CRLF the next time Git touches it

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ echo "Je modifie README.md deuxieme fois pour 3.8!" >> README.md

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status -s
 M README.md
A  pom.xml
?? .idea/
?? JournalNovembre.md
?? src/
```

* README est modifié appres un commit sur lui. Il est committed mais modifié. *
*  pom.xml est added il est sur l' etape staged mais pas dans le snapshot, pas dans le commit. *
*  ?? il y a des fichiers qui ne sont pas staged pour être dans un commit. *
* AM - je ne vois pas un tel index - je le verais si j'avais un fichier added (staged) puis modifié mais sans un commit.*

# 4 — Sortir de l'index

## 10. Indexez un fichier, puis retirez-le de l'index sans perdre vos modifications. Trouvez la commande dans la sortie de git status : Git l'affiche. Notez-la dans journal.md et dites dans quelle zone le fichier se trouve après.

```
MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git restore --staged pom.xml

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status -s
 M README.md
?? .idea/
?? JournalNovembre.md
?? pom.xml
?? src/
```


## 11. Lancez git log --oneline. Notez le nombre de commits et les sept caractères du plus récent.

```
MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git log --oneline
52816ff (HEAD -> master) Complète le README
e820bca Ajoute le README
```

* pour avoir Terminé quand : git status est propre (« nothing to commit, working tree clean »), les trois fichiers du projet sont versionnés, et vous savez, sans hésiter, quelle commande déplace un fichier vers chacune des trois zones. je pense que je dois faire un commit* 

```

~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit -m "README modifie deuxieme fois"
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   README.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .idea/
        JournalNovembre.md
        pom.xml
        src/

no changes added to commit (use "git add" and/or "git commit -a")

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   README.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .idea/
        JournalNovembre.md
        pom.xml
        src/

no changes added to commit (use "git add" and/or "git commit -a")

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git add README.md
warning: in the working copy of 'README.md', LF will be replaced by CRLF the next time Git touches it

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit -m "README modifie deuxieme fois"
[master bd62738] README modifie deuxieme fois
 1 file changed, 1 insertion(+)

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .idea/
        JournalNovembre.md
        pom.xml
        src/

nothing added to commit but untracked files present (use "git add" to track)
```

* nothing added to commit but untracked files present (use "git add" to track) 
* pour le faire nothing to commit, working tree clean  je dois fair git add . pour ajouter tous et puis commit. et comme ça je crois que le working tree sera clean 


```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git add .
warning: in the working copy of '.idea/misc.xml', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of 'JournalNovembre.md', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of 'pom.xml', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of 'src/App.java', LF will be replaced by CRLF the next time Git touches it

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit -m "Ajouter tous les fichiers pour avoir un nothing to commit, working tree clean"
[master 0a090f5] Ajouter tous les fichiers pour avoir un nothing to commit, working tree clean
 9 files changed, 414 insertions(+)
 create mode 100644 .idea/.gitignore
 create mode 100644 .idea/compiler.xml
 create mode 100644 .idea/encodings.xml
 create mode 100644 .idea/jarRepositories.xml
 create mode 100644 .idea/misc.xml
 create mode 100644 .idea/vcs.xml
 create mode 100644 JournalNovembre.md
 create mode 100644 pom.xml
 create mode 100644 src/App.java

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
nothing to commit, working tree clean


```

# TP 03 — Opérations courantes (local)

## Socle

* avant de metre les deux dans .gitignore *

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .gitignore
        build/
        config.local

no changes added to commit (use "git add" and/or "git commit -a")
```

* je les ajoute *

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .gitignore

no changes added to commit (use "git add" and/or "git commit -a")

```

### 3. Indexez build/sortie.bin de force (git add -f), constatez qu'il passe, puis retirez-le de l'index. Écrivez en une phrase, dans journal.md, ce que .gitignore empêche exactement — et ce qu'il n'empêche pas.

* Avant indexer build/sortie.bin *

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .gitignore

no changes added to commit (use "git add" and/or "git commit -a")
```

* apres les indexer (add)

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git add -f build/sortie.bin

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        new file:   build/sortie.bin

Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .gitignore
```

* il est passe parce que j'ai utilisé force 
```
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        new file:   build/sortie.bin
```

* puis retirez-le de l'index

```

~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git restore --staged build/sortie.bin

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .gitignore

no changes added to commit (use "git add" and/or "git commit -a")

```


* apprez l'avoir retire c'est encore une fois invisible pour git commands mais si je utilize -f , je le force d'etre indexé

### 4. Créez un dossier logs/ vide et faites-le apparaître dans l'historique. Git ne versionne pas les dossiers vides : trouvez la convention (un fichier .gitkeep) et dites pourquoi elle est nécessaire.

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ mkdir logs

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master                                            
Changes not staged for commit:                              
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .gitignore

no changes added to commit (use "git add" and/or "git commit -a")
```
* Après avoir créé le dossier j'apperçois qu'il n'est pas traqué par `git status`. Il est invisible car il est vide. 

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ touch logs/.gitkeep

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .gitignore
        logs/

no changes added to commit (use "git add" and/or "git commit -a")
```

* Maintenant, il peut être aperçu par `git status`. 

### 5. Ajoutez un .gitattributes qui force *.sh en text eol=lf. Créez un script.sh, commitez, puis vérifiez avec git ls-files --eol script.sh. Notez ce qu'affiche la colonne i/ (index) et la colonne w/ (working tree).

*Ajoutez un .gitattributes qui force *.sh en text eol=lf
```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ touch .gitattributes

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ echo "*.sh text eol=lf" > .gitattributes

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ cat .gitattributes
*.sh text eol=lf
```


``` 
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git ls-files --eol script.sh
i/lf    w/mixed attr/text eol=lf        script.sh
```

* Working tree a mixed attr - je pense que ça veut dire mixed line endings.


### 6. Faites trois commits successifs sur src/App.java. Chacun porte un seul changement, et un message court à l'impératif qui dit ce que fait le commit (« Ajoute la recherche par code »). Avant chaque git commit, relisez git diff --staged : c'est exactement ce qui va partir.

```
MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git add src/App.java
warning: in the working copy of 'src/App.java', LF will be replaced by CRLF the next time Git touches it

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git diff --staged
diff --git a/src/App.java b/src/App.java
index 378055c..ee480e6 100644
--- a/src/App.java
+++ b/src/App.java
@@ -22,6 +22,22 @@ public class App {
         return product;
       }

+      public static int fibonacci(int n) {
+        int f0 = 0;
+        int f1 = 1;
+        int fn = 0;
+        if (n <= 1) {
+          return n;
+        } else {
+          for(int i = 2; i <= n; ++i) {
+            fn = f0 + f1;
+            f0 = f1;
+            f1 = fn;
+          }
+
+          return fn;
+        }
+
   }

 }

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit -m "Ajouter un method fibonacci"
[master d57f926] Ajouter un method fibonacci
 1 file changed, 16 insertions(+)

```

* Avec git diff --staged Je peux voir exactement ce qu'il y aura dans le commit. 


### 7. Le dernier message est mauvais : corrigez-le avec git commit --amend. Avant de lancer la commande, écrivez dans journal.md, avec l'heure, si l'empreinte du dernier commit va changer. Comparez ensuite git log --oneline avant et après : notez les deux empreintes. Que s'est-il passé ? Répondez dans journal.md.


* Je pense que le hash va changer. 

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git log --oneline
d57f926 (HEAD -> master) Ajouter un method fibonacci
b0fd931 Ajouter method factorial
```
* 11.11.2026 19:04
*  d57f926 C'est le hash du dernier commit. Je vais changer le message du commit, mais je prevois que le hash va changer


```
 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit --amend -m "Ajouter method fibonnacci"
[master e3c3ca7] Ajouter method fibonnacci
 Date: Wed Nov 11 18:56:10 2026 +0100
 1 file changed, 16 insertions(+)

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git log --oneline -1
e3c3ca7 (HEAD -> master) Ajouter method fibonnacci

```

* e3c3ca7 est le nouveau hash. 



### 8. Affichez l'historique en graphe : git log --oneline --graph --decorate --all. Puis la différence entre les deux derniers commits : git diff HEAD~1 HEAD.

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git log --oneline --graph --decorate --all
* e3c3ca7 (HEAD -> master) Ajouter method fibonnacci
* b0fd931 Ajouter method factorial
* 748afb9 Ajouter method pour output
* aebb794 Ajouter shell script
* a3ffd3e Ajouter logs directory
* 40b6ef7 Ajouter derniere modification de Journal.md
* 0a090f5 Ajouter tous les fichiers pour avoir un nothing to commit, working tree clean
* bd62738 README modifie deuxieme fois
* 52816ff Complète le README
* e820bca Ajoute le README

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ get diff HEAD~1 HEAD
bash: get: command not found

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git diff HEAD~1 HEAD
diff --git a/src/App.java b/src/App.java
index 378055c..ee480e6 100644
--- a/src/App.java
+++ b/src/App.java
@@ -22,6 +22,22 @@ public class App {
         return product;
       }

+      public static int fibonacci(int n) {
+        int f0 = 0;
+        int f1 = 1;
+        int fn = 0;
+        if (n <= 1) {
+          return n;
+        } else {
+          for(int i = 2; i <= n; ++i) {
+            fn = f0 + f1;
+            f0 = f1;
+            f1 = fn;
+          }
+
+          return fn;
+        }
+
   }

 }

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git log --oneline --graph --decorate --all
* e3c3ca7 (HEAD -> master) Ajouter method fibonnacci
* b0fd931 Ajouter method factorial
* 748afb9 Ajouter method pour output
* aebb794 Ajouter shell script
* a3ffd3e Ajouter logs directory
* 40b6ef7 Ajouter derniere modification de Journal.md
* 0a090f5 Ajouter tous les fichiers pour avoir un nothing to commit, working tree clean
* bd62738 README modifie deuxieme fois
* 52816ff Complète le README
* e820bca Ajoute le README

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november

```

### 9. Créez doc/brouillon.md, commitez-le. Supprimez-le ensuite avec rm (ou l'explorateur) et lancez git status. Que faut-il faire de plus pour que la suppression entre dans le prochain commit ?


```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git add doc/brouillon.md
warning: in the working copy of 'doc/brouillon.md', LF will be replaced by CRLF the next time Git touches it

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit "Ajouter le document"
error: pathspec 'Ajouter le document' did not match any file(s) known to git

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit -m "Ajouter le document"
[master 89e08b6] Ajouter le document
 2 files changed, 172 insertions(+)
 create mode 100644 doc/brouillon.md

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .gitignore
        f

no changes added to commit (use "git add" and/or "git commit -a")

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ rm doc/brouillon.md

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add/rm <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md
        deleted:    doc/brouillon.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .gitignore
        f

no changes added to commit (use "git add" and/or "git commit -a")
```

* `deleted:    doc/brouillon.md` Le fichier est toujours indexé. Pour qu' il n'existe pas dans la version Prochaine je dois faire un update au fichiers indexés. 
```
 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git add -u
warning: in the working copy of 'JournalNovembre.md', LF will be replaced by CRLF the next time Git touches it

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        modified:   JournalNovembre.md
        deleted:    doc/brouillon.md

Untracked files:
  (use "git add <file>..." to include in what will be committed)
        .gitignore
        f


```


* comme je vois encore `deleted: doc/ brouillon.md` je dois aussi faire un commit.



### 10. Créez doc/notes.md, commitez-le, puis supprimez-le cette fois avec git rm doc/notes.md. Comparez avec l'étape 9 : qu'est-ce que git rm fait en une seule commande ?


```
 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ echo "# Notes" > doc/notes.md

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git add doc/notes.md                                                                                                                           
warning: in the working copy of 'doc/notes.md', LF will be replaced by CRLF the next time Git touches it

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit -m "Ajouted notes.md"
[master d579aa4] Ajouted notes.md
 3 files changed, 28 insertions(+)
 create mode 100644 .gitignore
 create mode 100644 doc/notes.md

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git rm doc/notes.md
rm 'doc/notes.md'

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        deleted:    doc/notes.md

Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md
```

* `rm` a supprimé seulement les fichiers du working directory. `git rm` supprime le fichier du working directory, et il l'a indexé pour qu'il soit supprimé. Il me faut juste un commit 


```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git commit -m "Supprimer notes.md"
[master 72b4bb3] Supprimer notes.md
 1 file changed, 1 deletion(-)
 delete mode 100644 doc/notes.md

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

no changes added to commit (use "git add" and/or "git commit -a")
```

### 11. Vous découvrez que build/sortie.bin avait été commité avant que le .gitignore n'existe (rejouez le cas : git add -f build/sortie.bin, commitez). Vous voulez qu'il cesse d'être suivi tout en restant sur votre disque. Trouvez l'option de git rm qui fait cela, appliquez-la, commitez, et vérifiez avec git status qu'il est redevenu non suivi — donc ignoré. Notez l'option et ce qu'elle laisse derrière elle.

* la commande est `git rm --cached`

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git rm --cached build/sortie.bin
rm 'build/sortie.bin'

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        deleted:    build/sortie.bin

Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

```

```

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ ls build/sortie.bin
build/sortie.bin

```


### 12. Renommez src/App.java en src/Inventaire.java avec git mv, et regardez git status -s : Git parle-t-il d'un renommage, ou d'une suppression plus d'un ajout ?

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git mv src/App.java src/Inventaire.java

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        renamed:    src/App.java -> src/Inventaire.java

Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md


Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status -s
 M JournalNovembre.md
R  src/App.java -> src/Inventaire.java
```

* Le fichier est indexé avec Git, il le reconnaît. c'est un fichier qu'il a déjà connecté. 
* il est staged - indexé.
### 13. Modifiez src/Inventaire.java sans l'indexer et lancez git diff : vous voyez la modification. Indexez-la, relancez git diff — que constatez-vous ? Lancez alors git diff --staged. Écrivez dans journal.md ce que compare chacune des deux commandes.

```
+// Testing git diff
```

* j'ai ajouté un commentaire à Inventaire.java et il apparait dans git diff

* `git diff staged` montre: 

```

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git diff --staged
diff --git a/src/App.java b/src/Inventaire.java
similarity index 100%
rename from src/App.java
rename to src/Inventaire.java
```

* git diff compare le working directory avec staging area.

* git diff --staged compare staging area avec le dernier commit

### 14. Modifiez src/Inventaire.java sans l'indexer, puis annulez la modification. Quelle commande ?

* J'ai ajouté une ligne dans le fichier. 
* J'ai utilisé la commande `git restore src/Inventaire.java`
* La ligne nouvelle est disparu du fichier, parce qu git a restauré la version indexé

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        renamed:    src/App.java -> src/Inventaire.java

Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md
        modified:   src/Inventaire.java


Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git restore src/Inventaire.java

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
        renamed:    src/App.java -> src/Inventaire.java

Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md

```


### 16. Remplissez ce tableau dans journal.md ; gardez-le, les TP suivants s'en servent :


Je veux annuler…            	Commande            	    Ce que je perds
une modification non indexée    git restore <file> 	  	    Toutes les modifications non sauvegardées depuis la dernière version indexé


une indexation 	  	            git restore --staged <file> Les changements sont toujours dans la working directory, mais ils ne sont plus indexés.
le message du dernier commit 	git commit --amend          Le message du dernier commit et son hash.   	 

### 17. Modifiez README.md sans l'indexer, puis git stash push -m "essai A". Modifiez ensuite src/Inventaire.java et git stash push -m "essai B". Vérifiez que le répertoire de travail est propre et lancez git stash list.


```
 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
nothing to commit, working tree clean

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git stash list
stash@{0}: On master: essai B
stash@{1}: On master: essai A
```

### 18. Avant de lancer git stash pop, écrivez dans journal.md, avec l'heure : l'essai qui va ressortir, et le nom (stash@{…}) que portera celui qui reste. Lancez git stash pop, puis git stash list, et notez l'écart avec votre prédiction s'il y en a un.

* 12.11.2026 - 17:05 - je prevois que git stash pop va restaurer essai B, comme il es le plus recent - `stash@{0}: On master: essai B`
* Puis essai A va devenir stash@{0}
```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git stash pop
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md
        modified:   src/Inventaire.java

no changes added to commit (use "git add" and/or "git commit -a")
Dropped refs/stash@{0} (d5d7e615762eba8231682aa770380254dc83d736)

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$  git stash list
stash@{0}: On master: essai A

```

### 19. Récupérez le second essai avec git stash apply cette fois, puis relancez git stash list. Quelle différence entre apply et pop ? Videz la pile quand vous avez répondu.
```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git stash apply
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md
        modified:   README.md
        modified:   src/Inventaire.java

no changes added to commit (use "git add" and/or "git commit -a")

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git status
On branch master
Changes not staged for commit:
  (use "git add <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
        modified:   JournalNovembre.md
        modified:   README.md
        modified:   src/Inventaire.java

no changes added to commit (use "git add" and/or "git commit -a")

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git stash list
stash@{0}: On master: essai A
```

* git stash apply a garder essai A dans le stash. il a restauré les changements et il n' a pas supprimé le stash
* `git stash clear` pur vider le stash


### 20. Posez deux alias utiles, par exemple :

```
~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git config --global alias.st "status -s"

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git st
 M JournalNovembre.md
 M README.md
 M src/Inventaire.java

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git config --global alias.lg "log --oneline --graph --decorate --all"

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git lg
* 64dd5b3 (HEAD -> master) Sauvegarder Inventory et Journal
* 7b1f1bb Supprimmer build/sortie.bin
* 6adf4aa Ajouter build/sortie.bin
* 72b4bb3 Supprimer notes.md
* d579aa4 Ajouted notes.md
* 1b7e266 Remove draft document
* 89e08b6 Ajouter le document
* e3c3ca7 Ajouter method fibonnacci
* b0fd931 Ajouter method factorial
* 748afb9 Ajouter method pour output
* aebb794 Ajouter shell script
* a3ffd3e Ajouter logs directory
* 40b6ef7 Ajouter derniere modification de Journal.md
* 0a090f5 Ajouter tous les fichiers pour avoir un nothing to commit, working tree clean
* bd62738 README modifie deuxieme fois
* 52816ff Complète le README
* e820bca Ajoute le README

Toshiba@DESKTOP-R60LSV4 MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git config --global --get-regexp alias
alias.st status -s
alias.lg log --oneline --graph --decorate --all
```

* Trés utile pour coustumizer git à mes routines que je fais chaque jour.


### 21. Lancez git lg et collez la sortie dans journal.md.

```
MINGW64 ~/Desktop/ESAIP/devOps/november/enonce/tp-02-zones-git/inventaire (master)
$ git lg
* 64dd5b3 (HEAD -> master) Sauvegarder Inventory et Journal
* 7b1f1bb Supprimmer build/sortie.bin
* 6adf4aa Ajouter build/sortie.bin
* 72b4bb3 Supprimer notes.md
* d579aa4 Ajouted notes.md
* 1b7e266 Remove draft document
* 89e08b6 Ajouter le document
* e3c3ca7 Ajouter method fibonnacci
* b0fd931 Ajouter method factorial
* 748afb9 Ajouter method pour output
* aebb794 Ajouter shell script
* a3ffd3e Ajouter logs directory
* 40b6ef7 Ajouter derniere modification de Journal.md
* 0a090f5 Ajouter tous les fichiers pour avoir un nothing to commit, working tree clean
* bd62738 README modifie deuxieme fois
* 52816ff Complète le README
* e820bca Ajoute le README
```