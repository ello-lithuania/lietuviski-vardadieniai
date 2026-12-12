(ns vardadieniai.core
  "Lithuanian name days (vardadieniai). Data: https://dovanasuvardu.lt/vardadieniai/ (CC BY-SA 4.0)."
  (:require [clojure.edn :as edn]
            [clojure.java.io :as io]))

(def homepage "https://dovanasuvardu.lt/vardadieniai/")

(def calendar
  "Map of \"MM-DD\" to the names celebrated on that day."
  (delay (edn/read-string (slurp (io/resource "vardadieniai/vardadieniai.edn") :encoding "UTF-8"))))

(defn names-on
  "Names celebrated on the given month (1-12) and day."
  [month day]
  (get @calendar (format "%02d-%02d" month day) []))

(defn days-for
  "Days (\"MM-DD\") on which the name is celebrated."
  [name]
  (vec (for [[day names] (sort @calendar) :when (some #{name} names)] day)))

(defn today
  "Names celebrated today."
  []
  (let [d (java.time.LocalDate/now)]
    (names-on (.getMonthValue d) (.getDayOfMonth d))))
