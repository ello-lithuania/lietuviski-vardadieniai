(ns build
  (:require [clojure.tools.build.api :as b]
            [deps-deploy.deps-deploy :as dd]))

(def lib 'net.clojars.ellolt/vardadieniai)
(def version "1.2.0")
(def class-dir "target/classes")
(def jar-file (format "target/%s-%s.jar" (name lib) version))

(defn- pom-data []
  [[:description "Lithuanian name days (vardadieniai): the names celebrated on every day of the year, 366 days, 2 381 first names."]
   [:url "https://dovanasuvardu.lt/vardadieniai/"]
   [:licenses [:license [:name "MIT"] [:url "https://opensource.org/license/mit"]]]
   [:developers [:developer [:name "Dovanos su vardu"] [:url "https://dovanasuvardu.lt/"]]]
   [:organization [:name "Dovanos su vardu"] [:url "https://dovanasuvardu.lt/"]]])

(defn jar [_]
  (b/delete {:path "target"})
  (b/write-pom {:class-dir class-dir
                :lib lib
                :version version
                :basis (b/create-basis {:project "deps.edn"})
                :src-dirs ["src"]
                :resource-dirs ["resources"]
                :scm {:url "https://github.com/ello-lithuania/lietuviski-vardadieniai"
                      :connection "scm:git:https://github.com/ello-lithuania/lietuviski-vardadieniai.git"
                      :tag (str "V" version)}
                :pom-data (pom-data)})
  (b/copy-dir {:src-dirs ["src" "resources"] :target-dir class-dir})
  (b/jar {:class-dir class-dir :jar-file jar-file}))

(defn deploy [_]
  (jar nil)
  (dd/deploy {:installer :remote
              :artifact (b/resolve-path jar-file)
              :pom-file (b/pom-path {:lib lib :class-dir class-dir})}))
