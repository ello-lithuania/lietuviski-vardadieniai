(ns vardadieniai.core-test
  (:require [clojure.test :refer [deftest is]]
            [vardadieniai.core :as v]))

(deftest lookups
  (is (seq (v/names-on 1 1)))
  (is (= 366 (count @v/calendar)))
  (is (some #{"03-04"} (v/days-for "Kazimieras"))))
