(ns kindergarten-garden
  (:require [clojure.string :as str]))

(def children ["Alice", "Bob", "Charlie", "David", "Eve", "Fred", "Ginny",
               "Harriet", "Ileana", "Joseph", "Kincaid", "Larry"])

(def plants
  (zipmap "VRCG" [:violets :radishes :clover :grass]))

(defn- ->key [name] (keyword (str/lower-case name)))

(defn- process-line [line]
  (->> line
       (partition 2)
       (map list children)
       (reduce (fn [m [k v]]
                 (into m {(->key k) (mapv plants v)}))
               {})))

(defn garden [diagram]
  (->> diagram
       str/split-lines
       (map process-line)
       (apply merge-with into)))

; alternative solution
;(defn garden
;  ([rows] (garden rows children))
;  ([rows names]
;   (let [people (map ->key (sort names))
;         in-twos (partial partition 2)
;         [first-row second-row] (str/split-lines rows)
;         joined (map concat (in-twos first-row) (in-twos second-row))
;         planted (map #(map plants %) joined)]
;     (zipmap people planted))))